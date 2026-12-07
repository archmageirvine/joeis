package irvine.oeis.a341;

import irvine.oeis.a064.A064216;
import irvine.oeis.a329.A329901;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A341352 Inverse permutation to A341351.
 * @author Gregory Morse
 */
public class A341352 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A341352() {
    super(1, new A064216(), new A329901()::a);
  }
}
