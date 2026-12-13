package irvine.oeis.a091;

import irvine.oeis.LambdaSequence;

/**
 * A091754 Fifth column (m=6) of array A091752 ((-1,2)Stirling2).
 * @author Gregory Morse
 */
public class A091754 extends LambdaSequence {

  /** Construct the sequence. */
  public A091754() {
    this(new A091752());
  }

  private A091754(final A091752 table) {
    super(3, n -> table.a(n, 6));
  }
}
