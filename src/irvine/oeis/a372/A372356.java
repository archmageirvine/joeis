package irvine.oeis.a372;



/**
 * A372356 Array read by upward antidiagonals: A(n, k) = A372354(1+n,k)-A372354(n,k), n,k &gt;= 1.
 * @author Gregory Morse
 */
public class A372356 extends A372355 {

  /** Construct the sequence. */
  public A372356() {
    super(new A372354());
  }
}
