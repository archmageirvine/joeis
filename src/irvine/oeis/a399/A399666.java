package irvine.oeis.a399;

import irvine.oeis.a003.A003418;
import irvine.oeis.a111.A111594;

/**
 * A399666 Triangle read by rows: The Bell transform of the least common multiple of {1, 2, ..., n}. (LCM(n) = A003418(n)).
 * @author Gregory Morse
 */
public class A399666 extends A111594 {

  /** Construct the sequence. */
  public A399666() {
    super(0, new A003418());
  }
}
