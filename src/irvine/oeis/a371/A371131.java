package irvine.oeis.a371;

import irvine.oeis.InverseSequence;
import irvine.oeis.a370.A370820;

/**
 * A371131 Least number with exactly n distinct divisors of prime indices. Position of first appearance of n in A370820.
 * @author Gregory Morse
 */
public class A371131 extends InverseSequence {

  /** Construct the sequence. */
  public A371131() {
    super(0, 0, new A370820());
  }
}
