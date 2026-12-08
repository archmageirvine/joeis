package irvine.oeis.a349;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a339.A339399;

/**
 * A349523 a(n) = Sum_{k=1..n} A339399(k).
 * @author Gregory Morse
 */
public class A349523 extends PartialSumSequence {

  /** Construct the sequence. */
  public A349523() {
    super(1, new A339399());
  }
}
