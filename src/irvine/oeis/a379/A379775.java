package irvine.oeis.a379;

/**
 * A379775 a(1) = 2. For n &gt; 1, a(n) = smallest prime factor of c=2*a(n-1)-1 that is not in {a(1), ..., a(n-1)}; if all prime factors of c are in {a(1), ..., a(n-1)}, then we try the next value of c, which is 2*c-1; and so on.
 * @author Gregory Morse
 */
public class A379775 extends A379652 {

  /** Construct the sequence. */
  public A379775() {
    super(2, 2, -1);
  }
}
