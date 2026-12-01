package irvine.oeis.a266;

import irvine.oeis.DirectSequence;
import irvine.oeis.a004.A004001;
import irvine.oeis.a087.A087686;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A266188 a(n) = A004001(A087686(n)).
 * @author Gregory Morse
 */
public class A266188 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A266188() {
    super(1, DirectSequence.create(new A004001()), new A087686());
  }
}
