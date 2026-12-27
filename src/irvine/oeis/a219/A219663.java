package irvine.oeis.a219;

import irvine.oeis.Combiner;

/**
 * A219663 Number of times an odd number is encountered, when going from (n+1)!-1 to n!-1 using the iterative process described in A219652.
 * @author Gregory Morse
 */
public class A219663 extends Combiner {

  /** Construct the sequence. */
  public A219663() {
    super(1, new A219661(), new A219662(), SUBTRACT);
  }
}
