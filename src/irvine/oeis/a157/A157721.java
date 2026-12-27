package irvine.oeis.a157;

/**
 * A157721 a(n) = 0 if n is 1 or a prime, otherwise a(n) = product of composite (nonprime) divisors of n.
 * @author Gregory Morse
 */
public class A157721 extends A157195 {

  /** Construct the sequence. */
  public A157721() {
    super(true);
  }
}
