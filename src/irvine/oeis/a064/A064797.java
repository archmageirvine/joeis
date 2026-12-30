package irvine.oeis.a064;

/**
 * A064797 Largest integer m such that every permutation (p_1, ..., p_n) of (1, ..., n) satisfies lcm(p_i, p_{i+1}) &gt;= m for some i, 1 &lt;= i &lt;= n, where p_{n+1} = p_1.
 * @author Gregory Morse
 */
public class A064797 extends A064764 {

  /** Construct the sequence. */
  public A064797() {
    super(true);
  }
}
