package irvine.oeis.a091;

import irvine.oeis.LambdaSequence;

/**
 * A091756 Seventh column (m=8) of array A091752 ((-1,2)Stirling2).
 * @author Gregory Morse
 */
public class A091756 extends LambdaSequence {

  /** Construct the sequence. */
  public A091756() {
    this(new A091752());
  }

  private A091756(final A091752 table) {
    super(4, n -> table.a(n, 8));
  }
}
