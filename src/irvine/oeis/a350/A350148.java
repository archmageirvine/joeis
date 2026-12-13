package irvine.oeis.a350;

import irvine.oeis.FibbinaryMotifs;
import irvine.oeis.LambdaSequence;

/**
 * A350148
 * @author Gregory Morse
 */
public class A350148 extends LambdaSequence {

  /** Construct the sequence. */
  public A350148() {
    super(0, n -> FibbinaryMotifs.count(Math.toIntExact(n)));
  }
}
