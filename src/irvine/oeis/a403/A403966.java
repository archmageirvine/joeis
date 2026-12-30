package irvine.oeis.a403;

/**
 * A403966 a(n) = n# * Sum_{k=0..n-1} k# * Bernoulli(k, 1), where k# is the primorial A034386(k).
 * @author Gregory Morse
 */
public class A403966 extends A403964 {

  /** Construct the sequence. */
  public A403966() {
    super(true, true);
  }
}
