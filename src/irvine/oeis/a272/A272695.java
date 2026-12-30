package irvine.oeis.a272;

import irvine.math.cr.CR;
import irvine.oeis.LambdaSequence;

/**
 * A272695 Nearest integer to n*sin(n).
 * @author Gregory Morse
 */
public class A272695 extends LambdaSequence {

  /** Construct the sequence. */
  public A272695() {
    super(0, n -> CR.valueOf(n).sin().multiply(n).round());
  }
}
