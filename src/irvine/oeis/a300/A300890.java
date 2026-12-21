package irvine.oeis.a300;

/**
 * A300890 Lexicographically earliest sequence of distinct positive terms such that, for any n &gt; 0, 2*a(n) + a(n+1) is a Fibbinary number (A003714).
 * @author Gregory Morse
 */
public class A300890 extends A300868 {

  @Override
  protected long value(final long n, final long a, final long b, final long k) {
    return 2 * b + k;
  }
}
