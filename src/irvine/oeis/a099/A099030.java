package irvine.oeis.a099;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a089.A089066;

/**
 * A099030 Number of tone-rows in n-tone music.
 * @author Gregory Morse
 */
public class A099030 extends LambdaSequence {

  /** Construct the sequence. */
  public A099030() {
    super(3, A089066::count);
  }
}
