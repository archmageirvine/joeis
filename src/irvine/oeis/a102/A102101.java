package irvine.oeis.a102;

/**
 * A102101 Triangular matrix, read by rows, that satisfies: T(n,k) = [T^4](n-1,k) when n&gt;k&gt;=0, with T(n,n) = (n+1).
 * @author Gregory Morse
 */
public class A102101 extends A102086 {

  /** Construct the sequence. */
  public A102101() {
    super(0, 0, 0, 1);
  }
}
