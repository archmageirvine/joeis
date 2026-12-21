package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.oeis.a005.A005060;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403683 Least prime factor of 5^n - 4^n.
 * @author Gregory Morse
 */
public class A403683 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A403683() {
    super(2, new A005060().skip(2), v -> Functions.LPF.z(v));
  }
}
