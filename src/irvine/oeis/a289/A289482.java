package irvine.oeis.a289;

import irvine.oeis.LambdaSequence;

/**
 * A289482 Number of Dyck paths of semilength n^2 and height n.
 * @author Gregory Morse
 */
public class A289482 extends LambdaSequence {

  /** Construct the sequence. */
  public A289482() {
    super(n -> A289473.dyck(Math.multiplyExact(n, n), Math.toIntExact(n)));
  }
}
