package irvine.oeis.a327;

import irvine.math.group.AlternatingGroup;
import irvine.math.group.SymmetricGroup;
import irvine.math.polynomial.CycleIndex;
import irvine.math.polynomial.PairMultiply;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A327083 Array read by descending antidiagonals: A(n,k) is the number of oriented colorings of the edges of a regular n-dimensional simplex using up to k colors.
 * @author Gregory Morse
 */
public class A327083 extends UpperLeftTriangle {

  private final boolean mOriented;

  A327083(final boolean oriented) {
    super(1);
    mOriented = oriented;
  }

  /** Construct the sequence. */
  public A327083() {
    this(true);
  }

  static CycleIndex edges(final int n, final boolean oriented) {
    final CycleIndex vertices = oriented ? AlternatingGroup.create(n + 1).cycleIndex() : SymmetricGroup.create(n + 1).cycleIndex();
    // PairMultiply uses the second operand only for its coefficient.
    return vertices.op(PairMultiply.OP, CycleIndex.ONE);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return edges(n, mOriented).eval(k).toZ();
  }
}
