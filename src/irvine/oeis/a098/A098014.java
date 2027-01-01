package irvine.oeis.a098;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001223;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A098014 A098013/2.
 * @author Gregory Morse
 */
public class A098014 extends FilterSequence {

  /** Construct the sequence. */
  public A098014() {
    super(1, new SimpleTransformSequence(new A001223(), k -> k.divide2()), PRIME);
  }
}
