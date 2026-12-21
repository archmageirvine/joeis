package irvine.oeis.a358;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a196.A196563;

/**
 * A358854 Number of even digits necessary to write all the numbers from 0 up to n.
 * @author Gregory Morse
 */
public class A358854 extends LambdaSequence {

  /** Construct the sequence. */
  public A358854() {
    this(DirectSequence.create(new A196563()));
  }

  private A358854(final DirectSequence a196563) {
    super(0, n -> Integers.SINGLETON.sum(0, n, k -> a196563.a(Z.valueOf(k))));
  }
}
