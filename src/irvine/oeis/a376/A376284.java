package irvine.oeis.a376;

import irvine.math.cr.CR;
import irvine.oeis.a375.A375053;

/**
 * A376284 a(n) = least k such that (2n)^(2k)/(2 k)! &lt; 1.
 * @author Gregory Morse
 */
public class A376284 extends A375053 {

  /** Construct the sequence. */
  public A376284() {
    super(CR.TWO, 0);
  }
}
