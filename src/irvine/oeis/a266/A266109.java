package irvine.oeis.a266;

import irvine.oeis.DirectSequence;
import irvine.oeis.a087.A087686;
import irvine.oeis.a188.A188163;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A266109 a(n) = A087686(1+A188163(n)); second column of A265901, second row of A265903.
 * @author Gregory Morse
 */
public class A266109 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A266109() {
    this(DirectSequence.create(new A087686()));
  }

  private A266109(final DirectSequence repeats) {
    super(1, new A188163(), n -> repeats.a(n.add(1)));
  }
}
