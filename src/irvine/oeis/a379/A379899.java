package irvine.oeis.a379;

/**
 * A379899 a(1) = 2. For n &gt; 1, a(n) = smallest prime factor of c=a(n-1)+4 that is not in {a(1), ..., a(n-1)}; if all prime factors of c are in {a(1), ..., a(n-1)}, then we try the next value of c, which is c+4; and so on.
 * @author Gregory Morse
 */
public class A379899 extends A379652 {

  /** Construct the sequence. */
  public A379899() {
    super(2, 1, 4);
  }
}
