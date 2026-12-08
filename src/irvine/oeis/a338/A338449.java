package irvine.oeis.a338;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A338449 a(n) is the radical of A338338(n).
 * @author Gregory Morse
 */
public class A338449 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A338449() {
    super(1, new A338338(), Functions.RAD::z);
  }
}
