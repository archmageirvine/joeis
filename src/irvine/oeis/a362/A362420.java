package irvine.oeis.a362;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a046.A046315;

/**
 * A362420 Partial sum of the first n odd semiprimes.
 * @author Gregory Morse
 */
public class A362420 extends LambdaSequence {

  /** Construct the sequence. */
  public A362420() {
    this(DirectSequence.forceCreate(1, new A046315()));
  }

  private A362420(final DirectSequence a046315) {
    super(1, n -> Integers.SINGLETON.sum(1, n, i -> a046315.a(Z.valueOf(i))));
  }
}
