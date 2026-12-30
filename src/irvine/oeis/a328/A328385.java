package irvine.oeis.a328;

/**
 * A328385 If n is of the form p^p, a(n) = n, otherwise a(n) is the first number found by iterating the map x -&gt; A003415(x) that is different from n and either a prime, or whose degree (A051903) differs from the degree of n.
 * @author Gregory Morse
 */
public class A328385 extends A328384 {

  /** Construct the sequence. */
  public A328385() {
    super(true);
  }
}
