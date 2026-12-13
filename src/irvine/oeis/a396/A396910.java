package irvine.oeis.a396;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a321.A321793;

/**
 * A396910
 * @author Gregory Morse
 */
public class A396910 extends LambdaSequence {

  /** Construct the sequence. */
  public A396910() {
    super(1, n -> A321793.record(Math.toIntExact(n), 1));
  }
}
