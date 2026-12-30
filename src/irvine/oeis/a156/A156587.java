package irvine.oeis.a156;

/**
 * A156587 A new q-combination type general triangle sequence based on Stirling first polynomials: here q=5: m=4: t(n,k)=If[m == 0, n!, Product[Sum[(-1)^(i + k)*StirlingS1[k - 1, i]*(m + 1)^i, {i, 0, k - 1}], {k, 1, n}]]; b(n,k,m)=If[n == 0, 1, t[n, m]/(t[k, m]*t[n - k, m])].
 * @author Gregory Morse
 */
public class A156587 extends A156586 {

  /** Construct the sequence. */
  public A156587() {
    super(5);
  }
}
