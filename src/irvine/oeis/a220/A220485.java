package irvine.oeis.a220;

import irvine.oeis.DirectSequence;
import irvine.oeis.a016.A016897;
import irvine.oeis.a092.A092269;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A220485 spt(5n+4) where spt(n) = A092269(n).
 * @author Gregory Morse
 */
public class A220485 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A220485() {
    super(0, DirectSequence.create(new A092269()), new A016897());
  }
}
