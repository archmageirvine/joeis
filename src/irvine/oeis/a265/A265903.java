package irvine.oeis.a265;

/**
 * A265903 Square array read by descending antidiagonals: A(1,k) = A188163(k), and for n &gt; 1, A(n,k) = A087686(1+A(n-1,k)).
 * @author Gregory Morse
 */
public class A265903 extends A265901 {

  /** Construct the sequence. */
  public A265903() {
    super(true);
  }
}
