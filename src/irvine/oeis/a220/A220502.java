package irvine.oeis.a220;

import irvine.oeis.DirectSequence;
import irvine.oeis.a017.A017041;
import irvine.oeis.a092.A092269;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A220502 spt(7n+5) where spt(n) = A092269(n).
 * @author Gregory Morse
 */
public class A220502 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A220502() {
    super(0, DirectSequence.create(new A092269()), new A017041());
  }
}
