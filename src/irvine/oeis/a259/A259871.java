package irvine.oeis.a259;

/**
 * A259871 a(0)=1/2, a(1)=1; a(n) = n*a(n-1) + (n-2)*a(n-2) - 2*Sum_{j=1..n-1} a(j)*a(n-j) + 2*Sum_{j=0..n-1} a(j)*a(n-1-j).
 * @author Gregory Morse
 */
public class A259871 extends A259870 {

  /** Construct the sequence. */
  public A259871() {
    super(1, new long[] {1}, 2, -2, 2);
  }
}
