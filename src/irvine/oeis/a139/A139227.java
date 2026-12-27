package irvine.oeis.a139;

import irvine.math.function.Functions;
import irvine.oeis.triangle.DivisorRows;

/**
 * A139227 Array read by rows: row n lists the proper divisors of n-th Fibonacci number A000045(n).
 * @author Gregory Morse
 */
public class A139227 extends DivisorRows {

  /** Construct the sequence. */
  public A139227() {
    super(3, 3, n -> proper(divisors(Functions.FIBONACCI.z(n))));
  }
}
