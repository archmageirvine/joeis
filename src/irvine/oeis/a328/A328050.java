package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328050 a(n) = abs(A328049(n)).
 * @author Gregory Morse
 */
public class A328050 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A328050() {
    super(1, new A328049(), Z::abs);
  }
}
