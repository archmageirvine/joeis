package irvine.oeis.a403;

/**
 * A403965 a(n) = n# * Sum_{k=0..n-1} k# * Bernoulli(k, 0), where k# is the primorial A034386(k).
 * @author Gregory Morse
 */
public class A403965 extends A403964 {

  /** Construct the sequence. */
  public A403965() {
    super(true, false);
  }
}
