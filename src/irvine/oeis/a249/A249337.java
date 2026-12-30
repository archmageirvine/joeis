package irvine.oeis.a249;

/**
 * A249337 a(1) = 1, a(2) = 2; for n&gt;2, a(n) = number of values k in range 1 .. n-1 such that {sum of prime indices in the prime factorization of a(k)} = {sum of prime indices in the prime factorization of a(n-1)}, both counted with multiplicity.
 * @author Gregory Morse
 */
public class A249337 extends A249336 {

  /** Construct the sequence. */
  public A249337() {
    super(2);
  }
}
