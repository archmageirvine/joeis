package irvine.oeis.a187;

/**
 * A187922 Positions k of addition steps in Recam\u00e1n's sequence where A005132(k-1)-k = A005132(m) for some 0 &lt; m &lt; k.
 * @author Gregory Morse
 */
public class A187922 extends A187921 {

  @Override
  protected boolean accept(final long k, final long prev, final long current) {
    return prev > k && current > prev;
  }
}
