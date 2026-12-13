package irvine.oeis.a145;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A145346 A145312(n)/1440.
 * @author Gregory Morse
 */
public class A145346 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A145346() {
    super(0, new A145312(), k -> k.divide(1440));
  }
}
