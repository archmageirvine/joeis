package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.api.Matrix;
import irvine.math.group.MatrixField;
import irvine.math.lattice.Animal;
import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.lattice.PolyominoCode;
import irvine.math.matrix.SmallDenseMatrix;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;

/**
 * Exact site and bond Eden, random walk image, and internal DLA probabilities.
 * @author Gregory Morse
 */
public class PolyominoGrowthSequence extends Sequence1 {

  /** Rules for selecting the next cell. */
  public enum Model {
    /** Choose among perimeter sites uniformly. */
    SITE,
    /** Choose among outgoing bonds uniformly. */
    BOND,
    /** Start the next walk at the last discovered cell. */
    WALK,
    /** Start every walk at the original seed. */
    INTERNAL
  }

  private static final Lattice LATTICE = Lattices.Z2;
  private static final Q FOUR = new Q(4);
  private final Model mModel;
  private final boolean mNumerator;
  private final boolean mFixed;
  private Map<Z, Map<Integer, Q>> mLayer = Collections.singletonMap(Z.ONE, Collections.singletonMap(0, Q.ONE));
  private Iterator<Map.Entry<Z, Map<Integer, Q>>> mRows = mLayer.entrySet().iterator();

  /**
   * Construct the probability component sequence.
   * @param model growth rule
   * @param fixed true for one particular member of the dihedral orbit
   * @param numerator true for numerator, false for denominator
   */
  public PolyominoGrowthSequence(final Model model, final boolean fixed, final boolean numerator) {
    mModel = model;
    mFixed = fixed;
    mNumerator = numerator;
  }

  private static boolean adjacent(final long a, final long b) {
    return Math.abs(LATTICE.ordinate(a, 0) - LATTICE.ordinate(b, 0))
      + Math.abs(LATTICE.ordinate(a, 1) - LATTICE.ordinate(b, 1)) == 1;
  }

  private static void add(final Map<Z, Map<Integer, Q>> layer, final Z code, final int mark, final Q probability) {
    if (!probability.isZero()) {
      layer.computeIfAbsent(code, k -> new TreeMap<>()).merge(mark, probability, Q::add);
    }
  }

  private static List<Long> boundary(final Animal animal) {
    final List<Long> boundary = new ArrayList<>();
    for (final long p : animal.perimeter(LATTICE).points()) {
      if (!animal.contains(p)) {
        boundary.add(p);
      }
    }
    return boundary;
  }

  private void eden(final Map<Z, Map<Integer, Q>> layer, final Animal animal, final List<Long> exits, final Q probability) {
    final boolean bond = mModel == Model.BOND;
    final long total = bond ? animal.edgePerimeterSize(LATTICE) : exits.size();
    for (final long p : exits) {
      long weight = 1;
      if (bond) {
        weight = 0;
        for (final long q : animal.points()) {
          if (adjacent(p, q)) {
            ++weight;
          }
        }
      }
      final Z code = PolyominoCode.canonical(new Animal(animal, p), false).code();
      add(layer, code, 0, probability.multiply(weight).divide(total));
    }
  }

  private static Matrix<Q> green(final long[] points) {
    // The Dirichlet matrix 4I - A is nonsingular on a finite lattice animal.
    // Its inverse sums all in-animal walks before the exit, with the
    // factor 1/4 for the final step already included.
    final int n = points.length;
    final Matrix<Q> matrix = new SmallDenseMatrix<>(n, n, Q.ZERO);
    for (int i = 0; i < n; ++i) {
      matrix.set(i, i, FOUR);
      for (int j = 0; j < i; ++j) {
        if (adjacent(points[i], points[j])) {
          matrix.set(i, j, Q.NEG_ONE);
          matrix.set(j, i, Q.NEG_ONE);
        }
      }
    }
    return new MatrixField<>(n, Rationals.SINGLETON).inverse(matrix);
  }

  private void diffuse(final Map<Z, Map<Integer, Q>> layer, final Animal animal, final List<Long> exits,
                       final Map<Integer, Q> probability) {
    final long[] points = animal.points();
    final Matrix<Q> green = green(points);
    final Q[] mass = new Q[points.length];
    for (int j = 0; j < points.length; ++j) {
      mass[j] = probability.getOrDefault(PolyominoCode.index(points[j]), Q.ZERO);
    }
    for (final long p : exits) {
      final PolyominoCode.Form child = PolyominoCode.canonical(new Animal(animal, p), false);
      final int arrival = child.index(p);
      for (int j = 0; j < points.length; ++j) {
        if (!mass[j].isZero()) {
          Q exit = Q.ZERO;
          for (int i = 0; i < points.length; ++i) {
            if (adjacent(points[i], p)) {
              exit = exit.add(green.get(i, j));
            }
          }
          final int mark = mModel == Model.WALK ? arrival : child.index(points[j]);
          add(layer, child.code(), mark, mass[j].multiply(exit));
        }
      }
    }
  }

  private void advance() {
    final Map<Z, Map<Integer, Q>> next = new TreeMap<>();
    for (final Map.Entry<Z, Map<Integer, Q>> e : mLayer.entrySet()) {
      final Animal animal = PolyominoCode.decode(e.getKey());
      final List<Long> exits = boundary(animal);
      if (mModel == Model.SITE || mModel == Model.BOND) {
        eden(next, animal, exits, e.getValue().get(0));
      } else {
        diffuse(next, animal, exits, e.getValue());
      }
    }
    mLayer = next;
    mRows = mLayer.entrySet().iterator();
  }

  /**
   * Return the exact probability for the next shape in code order.
   * @return rational probability
   */
  public Q nextQ() {
    if (!mRows.hasNext()) {
      advance();
    }
    final Map.Entry<Z, Map<Integer, Q>> item = mRows.next();
    Q total = Q.ZERO;
    for (final Q q : item.getValue().values()) {
      total = total.add(q);
    }
    if (mFixed) {
      total = total.divide(PolyominoCode.orientations(PolyominoCode.decode(item.getKey())).size());
    }
    return total;
  }

  @Override
  public Z next() {
    final Q probability = nextQ();
    return mNumerator ? probability.num() : probability.den();
  }
}
