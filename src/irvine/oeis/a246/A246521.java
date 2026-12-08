package irvine.oeis.a246;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import irvine.math.lattice.Animal;
import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.lattice.PolyominoCode;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A246521 List of free polyominoes in binary coding, ordered by number of bits, then value of the binary code. Can be read as irregular table with row lengths A000105 (in which case the offset is 0).
 * @author Gregory Morse
 */
public class A246521 extends Sequence1 {

  /** Connectivity and symmetry conventions for the coded animals. */
  protected enum Mode {
    /** Edge-connected animals up to translation and dihedral symmetry. */
    FREE,
    /** Edge-connected animals up to translation only. */
    FIXED,
    /** Edge- or corner-connected animals up to dihedral symmetry. */
    POLYPLET,
    /** Animals connected by diagonal steps only. */
    CORNER
  }

  private final Mode mMode;
  private final Lattice mLattice;
  private Set<Animal> mAnimals;
  private Iterator<Z> mCodes;

  /** Construct the sequence. */
  public A246521() {
    this(Mode.FREE);
  }

  /**
   * Construct the desired encoding sequence.
   * @param mode connectivity and symmetry convention
   */
  protected A246521(final Mode mode) {
    mMode = mode;
    mLattice = mode == Mode.POLYPLET ? Lattices.Z2Q : Lattices.Z2;
    mCodes = (mode == Mode.FREE || mode == Mode.FIXED
      ? Collections.singletonList(Z.ZERO) : Collections.<Z>emptyList()).iterator();
  }

  private void advance() {
    if (mAnimals == null) {
      mAnimals = Collections.singleton(new Animal(mLattice.origin()));
    } else {
      final Set<Animal> next = new HashSet<>();
      for (final Animal animal : mAnimals) {
        next.addAll(PolyominoCode.children(animal, mLattice, mMode != Mode.FIXED));
      }
      mAnimals = next;
    }
    final List<Z> codes = new ArrayList<>(mAnimals.size());
    for (final Animal animal : mAnimals) {
      codes.add(mMode == Mode.FIXED ? PolyominoCode.fixed(animal)
        : PolyominoCode.canonical(animal, mMode == Mode.CORNER).code());
    }
    Collections.sort(codes);
    mCodes = codes.iterator();
  }

  @Override
  public Z next() {
    if (!mCodes.hasNext()) {
      advance();
    }
    return mCodes.next();
  }
}
