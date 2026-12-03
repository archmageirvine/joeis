package irvine.oeis.a220;

import irvine.oeis.DirectSequence;
import irvine.oeis.a092.A092269;
import irvine.oeis.a186.A186113;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A220503 spt(13n+6) where spt(n) = A092269(n).
 * @author Gregory Morse
 */
public class A220503 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A220503() {
    super(0, DirectSequence.create(new A092269()), new A186113());
  }
}
