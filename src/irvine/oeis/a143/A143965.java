package irvine.oeis.a143;

import irvine.oeis.a000.A000142;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A143965 Factorial eigentriangle: A119502 * (A051295 *0^(n-k)); 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A143965 extends Eigentriangle {

  /** Construct the sequence. */
  public A143965() {
    super(0, new A000142(), Input.COLUMN);
  }
}
