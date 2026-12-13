package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.TriangularCurve;
import irvine.util.Pair;

/**
 * A334475 a(n) is the X-coordinate of the n-th point of the space filling curve T defined in A334474; sequence A334476 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A334475 extends LambdaSequence {

  /** Construct the sequence. */
  public A334475() {
    this(false);
  }

  /**
   * Select the coordinate of the curve.
   * @param vertical whether to return the vertical coordinate
   */
  protected A334475(final boolean vertical) {
    super(0, n -> {
      final Pair<Long, Long> point = TriangularCurve.point(n);
      return Z.valueOf(vertical ? point.right() : point.left());
    });
  }
}
