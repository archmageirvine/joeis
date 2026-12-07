package irvine.oeis.a349;

import irvine.oeis.FilterSequence;
import irvine.oeis.a347.A347113;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A349411 a(n) = prime j = A347113(i)+1 in order of appearance.
 * @author Gregory Morse
 */
public class A349411 extends FilterSequence {

  /** Construct the sequence. */
  public A349411() {
    super(1, new SimpleTransformSequence(1, new A347113(), k -> k.add(1)),
      PRIME);
  }
}
