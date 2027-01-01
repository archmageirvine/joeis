package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.AdjacentFilterSequence;

/**
 * A339077 Numbers k such that k and k+1 are both coprime to their digital sum (A339076).
 * @author Gregory Morse
 */
public class A339077 extends AdjacentFilterSequence {

  /** Construct the sequence. */
  public A339077() {
    super(1, new A000027(), n -> Functions.GCD.z(n, Functions.DIGIT_SUM.z(n)).isOne());
  }
}
