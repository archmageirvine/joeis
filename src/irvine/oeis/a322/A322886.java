package irvine.oeis.a322;

import irvine.oeis.DirectSequence;
import irvine.oeis.a025.A025487;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A322886 Number of 3-generated Abelian groups of order A025487(n).
 * @author Gregory Morse
 */
public class A322886 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A322886() {
    super(1, DirectSequence.create(new A322885()), new A025487());
  }
}
