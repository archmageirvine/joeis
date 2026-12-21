package irvine.oeis.a369;

import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A369191 Number of labeled simple graphs covering n vertices with at most n edges.
 * @author Gregory Morse
 */
public class A369191 extends LambdaSequence {

  /** Construct the sequence. */
  public A369191() {
    super(0, n -> Integers.SINGLETON.sum(0, n, k -> A369199.count(n, k, false)));
  }
}
