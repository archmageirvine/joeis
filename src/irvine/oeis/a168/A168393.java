package irvine.oeis.a168;

import irvine.math.function.Functions;
import irvine.oeis.a024.A024675;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A168393 Moebius function of interprimes (A024675).
 * @author Gregory Morse
 */
public class A168393 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A168393() {
    super(1, new A024675(), n -> Functions.MOBIUS.z(n));
  }
}
