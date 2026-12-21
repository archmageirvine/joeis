package irvine.oeis.a128;

import irvine.oeis.triangle.SkewDyckTriangle;

/**
 * A128751 Number of ascents of length at least 2 in all skew Dyck paths of semilength n.
 * @author Gregory Morse
 */
public class A128751 extends SkewDyckTriangle {

  /** Construct the sequence. */
  public A128751() {
    // The examples and Maple program tabulate the distribution, not its first moment.
    super(0, 0, n -> n / 2, 2, (h, w, k) -> w.endsWith("UU") && !w.equals("UUU") ? k + 1 : k);
  }
}
