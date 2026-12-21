package irvine.oeis.a300;

/**
 * A300896 Lexicographically earliest sequence of distinct positive terms such that, for any n &gt; 0, a(n) + a(n+1) + a(n+2) is a Fibbinary number (A003714).
 * @author Gregory Morse
 */
public class A300896 extends A300868 {

  @Override
  protected long value(final long n, final long a, final long b, final long k) {
    return n < 3 ? k : a + b + k;
  }
}
