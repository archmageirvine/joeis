package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A339076 Numbers which are coprime to their digital sum (A007953).
 * @author Gregory Morse
 */
public class A339076 extends FilterSequence {

  /** Construct the sequence. */
  public A339076() {
    super(1, new A000027(), n -> n.gcd(Functions.DIGIT_SUM.z(n)).isOne());
  }
}
