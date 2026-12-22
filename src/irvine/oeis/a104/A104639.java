package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a196.A196563;

/**
 * A104639 Number of even digits in n^3.
 * @author Gregory Morse
 */
public class A104639 extends LambdaSequence {

  /** Construct the sequence. */
  public A104639() {
    this(DirectSequence.create(new A196563()));
  }

  private A104639(final DirectSequence a196563) {
    super(1, n -> a196563.a(Z.valueOf(n).pow(3)));
  }
}
