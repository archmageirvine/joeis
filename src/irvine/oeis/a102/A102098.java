package irvine.oeis.a102;

/**
 * A102098 Triangular matrix, read by rows, that satisfies: T(n,k) = [T^3](n-1,k) when n&gt;k&gt;=0, with T(n,n) = (n+1).
 * @author Gregory Morse
 */
public class A102098 extends A102086 {

  /** Construct the sequence. */
  public A102098() {
    super(0, 0, 1);
  }
}
