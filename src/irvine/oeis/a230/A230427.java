package irvine.oeis.a230;

/**
 * A230427 a(n)=0 if n is in the infinite trunk of factorial beanstalk (in A219666), otherwise the number of nodes (including leaves and the node n itself) in that finite branch of the beanstalk.
 * @author Gregory Morse
 */
public class A230427 extends A230425 {

  /** Construct the sequence. */
  public A230427() {
    super(Statistic.SIZE);
  }
}
