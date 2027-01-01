package irvine.oeis.a375;

import irvine.math.cr.CR;

/**
 * A375057 a(n) = least k such that (n*Pi)^(2*k)/(2*k)! &lt; 1.
 * @author Gregory Morse
 */
public class A375057 extends A375053 {

  /** Construct the sequence. */
  public A375057() {
    super(CR.PI, 0);
  }
}
