package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.oeis.a163.A163511;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A369458 Arithmetic derivative of the odd part of n, permuted by A163511 ("Doudna-sequence mirrored").
 * @author Gregory Morse
 */
public class A369458 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A369458() {
    super(0, new A163511(), v -> Functions.ARD.z(v.makeOdd()));
  }
}
