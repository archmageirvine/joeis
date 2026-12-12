package irvine.oeis.a345;

import irvine.math.z.Z;
import irvine.oeis.a174.A174344;
import irvine.oeis.a274.A274923;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A345440 Represent the ring R = {x+y*sqrt(-2): x, y rational integers} by the cells centered at the points (x,y) of a square grid, as in A345437; number the cells of the grid along a counterclockwise square spiral, with the cells at (0,0) and (1,0) numbered 0, 1; then a(n) is the norm x^2+2*y^2 of the element of R occupying the n-th cell.
 * @author Gregory Morse
 */
public class A345440 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A345440() {
    super(0, (n, s) -> s[0].a(n + 1).square().add(Z.valueOf(2).multiply(s[1].a(n + 1).square())),
      source(1, new A174344()), source(1, new A274923()));
  }
}
