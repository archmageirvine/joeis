package irvine.oeis.a293;

import irvine.math.z.Z;

/**
 * A293515 a(n) = Product_{d^k|n, d&gt;1, k&gt;1} prime(A286561(n,d)-1), where A286561(n,d) gives the highest exponent of d dividing n.
 * @author Gregory Morse
 */
public class A293515 extends A293514 {

  /** Construct the sequence. */
  public A293515() {
    super(Z::valueOf, 1);
  }
}
