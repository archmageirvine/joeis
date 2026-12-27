package irvine.oeis.a348;

/**
 * A348747 Fully multiplicative with a(2) = 1, a(3) = 2, a(5) = 3, a(A002144(1+n)) = A002144(n) and a(A002145(1+n)) = a(A002145(1+n)) for all n &gt;= 1, where A002144 and A002145 give the primes of the form 4k+1 and 4k+3 respectively.
 * @author Gregory Morse
 */
public class A348747 extends A348746 {

  /** Construct the sequence. */
  public A348747() {
    super(4, 1, true);
  }
}
