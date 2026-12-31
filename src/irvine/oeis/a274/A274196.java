package irvine.oeis.a274;

/**
 * A274196 Triangular array read by rows: g(n,k) = 1 for n &gt;= 0; g(n,k) = 0 if k &gt; n; g(n,k) = g(n-1,k-1) + g(n-1,4k) for n &gt; 0, k &gt; 1.
 * @author Gregory Morse
 */
public class A274196 extends A274190 {

  /** Construct the sequence. */
  public A274196() {
    super(4);
  }
}
